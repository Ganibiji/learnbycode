public class Main {
    public static void main(String[] args) {
        for (int score : new int[]{95, 72, 30}) {
            // A block case returns its value with yield
            String grade = switch (score / 10) {
                case 10, 9 -> "A";
                case 8, 7 -> {
                    String sign = score % 10 >= 5 ? "+" : "";
                    yield "B" + sign;
                }
                default -> {
                    System.out.println("needs review: " + score);
                    yield "F";
                }
            };
            System.out.println(score + " -> " + grade);
        }

        // yield also works with the colon form
        int days = switch ("feb") {
            case "feb":
                yield 28;
            default:
                yield 31;
        };
        System.out.println(days);
    }
}
