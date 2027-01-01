void main() {
    String[] input = IO.readln().split(" ");
    int a = Integer.parseInt(input[0]);
    int b = Integer.parseInt(input[1]);
    int max = a;
    if (b > a) {
        max = b;
    }
    IO.println(max);
}