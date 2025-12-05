public class text23 {
    public static void bubbleSort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return; // 数组为空或只有一个元素，无需排序
        }

        int n = arr.length;
        // 外层循环：控制排序轮数（最多n-1轮）
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false; // 标记本轮是否发生交换，优化排序
            // 内层循环：每轮比较相邻元素，将最大元素移到末尾
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // 交换相邻元素
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true; // 标记发生了交换
                }
            }
            // 若本轮未发生交换，说明数组已有序，提前退出
            if (!swapped) {
                break;
            }
        }
    }

    // 辅助方法：打印数组
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("排序前的数组：");
        printArray(arr);

        bubbleSort(arr);

        System.out.println("排序后的数组：");
        printArray(arr);
    }
}
