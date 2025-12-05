public class text13 {
    public static void main(String[] args) {
        // 定义整型数组
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        System.out.println("原数组：");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        System.out.println("\n\n逆序输出：");
        // 从最后一个元素开始遍历（索引从arr.length-1到0）
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }

        // 扩展：先反转数组再输出（可选方法）
        System.out.println("\n\n反转数组后顺序输出：");
        reverseArray(arr);
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }

    // 数组反转方法（原地反转，无需额外数组）
    public static void reverseArray(int[] arr) {
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            // 交换左右指针元素
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
}
