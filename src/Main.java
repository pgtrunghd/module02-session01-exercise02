void main() {
    Scanner sc = new Scanner(System.in);
    System.out.print("Nhập số thứ nhất (firstNumber): ");
    int firstNumber = Integer.parseInt(sc.nextLine());
    System.out.print("Nhập số thứ hai (secondNumber): ");
    int secondNumber = Integer.parseInt(sc.nextLine());
    System.out.println("\n--- Kết quả ---");
    System.out.printf("firstNumber = %d\n", firstNumber);
    System.out.printf("secondNumber = %d\n", secondNumber);
    System.out.printf("Tổng = %d\n", firstNumber + secondNumber);
    System.out.printf("Hiệu = %d\n", firstNumber - secondNumber);
    System.out.printf("Tích = %d\n", firstNumber * secondNumber);
    System.out.printf("Thương = %d\n", firstNumber / secondNumber);
    System.out.printf("Phần dư = %d\n", firstNumber % secondNumber);
    sc.close();
}