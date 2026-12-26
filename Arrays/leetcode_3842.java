import java.util.ArrayList;
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer>list = new ArrayList<>();
        int arr[] = new int[101];
        for(int i = 0;i<bulbs.size();i++)
        {
            arr[bulbs.get(i)] =  arr[bulbs.get(i)]+1;
        }
        for(int i = 1;i<arr.length;i++)
        {
            if(arr[i]>0 && arr[i]%2!=0)
            {
                list.add(i);
            }
        }
        return list;
    }
}