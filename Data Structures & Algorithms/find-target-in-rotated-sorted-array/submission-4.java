class Solution {
    public int search(int[] arr, int target) {
        int pivot = findPivot(arr);
        if (pivot == -1) {
            return binarySearch(arr, target, 0, arr.length - 1);
        }

        if (arr[pivot] == target) {
            return pivot;
        }

        if (target >= arr[0]) {
            return binarySearch(arr, target, 0, pivot - 1);
        }
        return binarySearch(arr, target, pivot + 1, arr.length - 1);
    }

    public int binarySearch(int[] arr, int target, int start, int end) {
        //Assuming that the given array is sorted in ascending order
        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return -1;
    }

    public int findPivot(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (mid < end && arr[mid] > arr[mid + 1]) {
                return mid;
            } if (mid > start && arr[mid] < arr[mid - 1]) {
                return mid - 1;
            }
            if (arr[mid] < arr[start]) {
                end = mid;
            } else {
                start = mid + 1;
            }
        }
        return -1;
    }

    // public int peakIndexInMountainArray(int[] arr) {

    //     int start = 0;
    //     int end = arr.length - 1;

    //     while (start < end) {
    //         int mid = start + (end - start) / 2;

    //         if (arr[mid] > arr[mid + 1]) {
    //             end = mid;
    //         } else {
    //             start = mid + 1;
    //         }
    //     }
    //     if (start == end) {
    //         return start;
    //     }
    //     return -1;
    // }

    public int binarySearchAsc(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;

        //Assuming that the given array is sorted in ascending order
        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return -1;
    }

    public int binarySearchDescending(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;

        //Assuming that the given array is sorted in ascending order
        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] > target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return -1;
    }
}
