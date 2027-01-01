void main() {
    String[] input = IO.readln().split(" ");
    double a = Double.parseDouble(input[0]);
    double b = Double.parseDouble(input[1]);
    if (a * b > 0) {
        IO.println("YES");
    } else {
        IO.println("NO");
    }
}