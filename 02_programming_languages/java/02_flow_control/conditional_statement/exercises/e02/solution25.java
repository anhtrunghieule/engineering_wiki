void main() {
    String[] input = IO.readln().split(" ");
    int a = Integer.parseInt(input[0]);
    int b = Integer.parseInt(input[1]);
    int x = Integer.parseInt(IO.readln());
    if ((x % a == 0) && (x % b == 0)) {
        IO.println("Both");
    } else if (x % a == 0) {
        IO.println("Upan");
    } else if (x % b == 0) {
        IO.println("Ipan");
    } else {
        IO.println("No");
    }
}