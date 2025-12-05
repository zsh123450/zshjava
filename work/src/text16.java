import java.util.Arrays;
public class text16 {
    public static int[] merge(int[] nums1, int[] nums2) {
        int len1 = nums1.length;
        int len2 = nums2.length;
        int[] merged = new int[len1 + len2];

        int i = 0, j = 0, k = 0; // i: nums1指针, j: nums2指针, k: merged指针

        // 同时遍历两个数组，比较元素大小
        while (i < len1 && j < len2) {
            if (nums1[i] <= nums2[j]) {
                merged[k++] = nums1[i++];
            } else {
                merged[k++] = nums2[j++];
            }
        }

        // 处理nums1剩余元素
        while (i < len1) {
            merged[k++] = nums1[i++];
        }

        // 处理nums2剩余元素
        while (j < len2) {
            merged[k++] = nums2[j++];
        }

        return merged;
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 3, 5, 7};
        int[] nums2 = {2, 4, 6, 8, 10};

        int[] result = merge(nums1, nums2);
        System.out.println("合并后的有序数组：" + Arrays.toString(result));
    }
}
