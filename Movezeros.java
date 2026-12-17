class Movezeros{
    public static void main(String args[]){
        int a[]={30,0,20,0,40,0,23};
        int n=a.length;
        for(int i=0,j=n;i<j;i++,j--){
            if(a[i]==0){
                int temp=a[i];
                a[i]=a[j];
                a[j]=temp;
            }

        }
        for(int i=0;i<n;i++){
            System.out.print(a[i]+" ");;
        }
        System.out.println();
    }
}