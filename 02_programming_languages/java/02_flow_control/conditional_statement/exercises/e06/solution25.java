void main() {
    String[] input = IO.readln().split(" ");
    int a = Integer.parseInt(input[0]);
    int b = Integer.parseInt(input[1]);
    int c = Integer.parseInt(input[2]);
    int d = Integer.parseInt(input[3]);
    int max = a;
    if (b >= max) {
        max = b;
    }
    if (c >= max) {
        max = c;
    }
    if (d >= max) {
        max = d;
    }
    IO.println(max);
}