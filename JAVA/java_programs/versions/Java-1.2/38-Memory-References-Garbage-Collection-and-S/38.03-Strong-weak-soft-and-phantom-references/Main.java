import java.lang.ref.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        // The four reference strengths
        Object strong = new Object();
        WeakReference<Object> weakToStrong = new WeakReference<>(strong);
        WeakReference<Object> weak = new WeakReference<>(new Object());
        SoftReference<byte[]> soft = new SoftReference<>(new byte[1024]);
        ReferenceQueue<Object> queue = new ReferenceQueue<>();
        PhantomReference<Object> phantom = new PhantomReference<>(new Object(), queue);

        System.gc();

        System.out.println("weak to a strongly held object: " + (weakToStrong.get() != null));
        System.out.println("weak only: " + (weak.get() != null));
        System.out.println("soft survives while memory is plentiful: " + (soft.get() != null));
        System.out.println("phantom.get() is always null: " + (phantom.get() == null));
        System.out.println("phantom enqueued: " + (queue.remove(1000) == phantom));
        java.lang.ref.Reference.reachabilityFence(strong);
    }
}
