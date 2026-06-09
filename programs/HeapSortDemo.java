import java.util.Scanner;

class HeapSortDemo {

public static void main(String[] args) {
Scanner obj = new Scanner(System.in);

int n = obj.nextInt();
int arr[] = new int[n];

for (int i = 0; i < n; i++)
arr[i] = obj.nextInt();

System.out.println("Before Sorting Array");
for (int i = 0; i < n; i++)
System.out.print(arr[i] + " ");

heapSort(arr);

System.out.println("\nAfter Sorting Array");
for (int i = 0; i < n; i++)
System.out.print(arr[i] + " ");
}

public static void heapSort(int arr[]) {
int n = arr.length;

for (int i = n / 2 - 1; i >= 0; i--)
heapify(arr, n, i);

for (int i = n - 1; i > 0; i--) {
int temp = arr[0];
arr[0] = arr[i];
arr[i] = temp;

heapify(arr, i, 0);
}
}

public static void heapify(int arr[], int n, int i) {
int largest = i;
int left = 2 * i + 1;
int right = 2 * i + 2;

if (left < n && arr[left] > arr[largest])
largest = left;

if (right < n && arr[right] > arr[largest])
largest = right;

if (largest != i) {
int temp = arr[i];
arr[i] = arr[largest];
arr[largest] = temp;

heapify(arr, n, largest);
}
}
}