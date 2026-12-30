import java.lang.classfile.ClassFile;
import java.lang.constant.*;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public class Main {
    public static void main(String[] args) throws Throwable {
        ClassDesc name = ClassDesc.of("Generated");
        MethodTypeDesc intToInt = MethodTypeDesc.of(ConstantDescs.CD_int, ConstantDescs.CD_int);

        // static int twice(int x) { return x + x; }
        byte[] bytes = ClassFile.of().build(name, clazz -> clazz.withMethodBody(
                "twice", intToInt, ClassFile.ACC_PUBLIC | ClassFile.ACC_STATIC,
                code -> code.iload(0).iload(0).iadd().ireturn()));

        // Load it and call the method
        var lookup = MethodHandles.lookup().defineHiddenClass(bytes, true);
        var twice = lookup.findStatic(lookup.lookupClass(), "twice",
                MethodType.methodType(int.class, int.class));
        System.out.println((int) twice.invokeExact(21));

        var model = ClassFile.of().parse(bytes);
        model.methods().forEach(m -> System.out.println("method " + m.methodName().stringValue()));
    }
}
