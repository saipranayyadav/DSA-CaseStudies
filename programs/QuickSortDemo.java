import java.util.Scanner;

class QuickSortDemo {

public static void main(String[] args) {
Scanner obj = new Scanner(System.in);

int n = obj.nextInt();
int arr[] = new int[n];

for(int i = 0; i < n; i++)
arr[i] = obj.nextInt();

System.out.println("Before Sorting Array");
for(int i = 0; i < n; i++)
System.out.print(arr[i] + " ");

quicksort(arr, 0, n - 1);

System.out.println("\nAfter Sorting Array");
for(int i = 0; i < n; i++)
System.out.print(arr[i] + " ");
}

public static void quicksort(int a[], int low, int high) {
int p;
if(low < high) {
p = partition(a, low, high);
quicksort(a, low, p - 1);
quicksort(a, p + 1, high);
}
}

public static int partition(int a[], int low, int high) {
int pivot = a[low];
int i = low + 1;
int j = high;
int temp;

while(i <= j) {

while(i <= high && a[i] <= pivot)
i++;

while(a[j] > pivot)
j--;

if(i < j) {
temp = a[i];
a[i] = a[j];
a[j] = temp;
}
}

temp = a[low];
a[low] = a[j];
a[j] = temp;

return j;
}
}