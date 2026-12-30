// No class declaration and no 'static' needed
void main() {
    var scores = new ArrayList<>(List.of(70, 95, 80));
    Collections.sort(scores);
    IO.println("sorted: " + scores);
    IO.println("best: " + scores.getLast());
    greet("compact source");
}

void greet(String who) {                 // methods live directly in the file
    IO.println("hello, " + who);
}
