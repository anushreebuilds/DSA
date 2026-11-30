import java.util.PriorityQueue;

public class minimize_maxDistanceOfGasStations {
     public static double bruteforce(int[] stations, int k) {
       int n=stations.length;
        int placedKs[]=new int[n-1];
       for(int j=1;j<=k;j++){
           double maxsec=-1;
           int maxind=-1;
           
           for(int i=0;i<n-1;i++){
               double diff =stations[i+1]-stations[i];
               double seclen=diff/(double)(placedKs[i]+1);
               
               if(maxsec<seclen){
                   maxsec=seclen;
                   maxind=i;
               }
           }
           placedKs[maxind]++;
       }
        double maxdis=-1;
        for(int i=0;i<n-1;i++){
            double diff=stations[i+1]-stations[i];
            double seclen = diff/(double)(placedKs[i]+1);
            maxdis=Math.max(maxdis,seclen);
        }
        return maxdis;
    }
    static class pair{
        double distance;
        int index;
        pair(double distance,int index){
            this.distance=distance;
            this.index=index;
        }
    }
    public static double better(int[] stations, int k) {
        int n=stations.length;
        int placed[]=new int[n-1];
      PriorityQueue<pair> pq = new PriorityQueue<>((x,y) ->Double.compare(y.distance,x.distance));
      for(int i=0;i<n-1;i++){
          pq.add(new pair(stations[i+1]-stations[i],i));
      }
      for(int i=1;i<=k;i++){
      pair top=pq.poll();
      int secInd=top.index;
      placed[secInd]++;
      
      double originaldiff= stations[secInd+1]-stations[secInd];
      double newseclen= originaldiff/(double)(placed[secInd]+1);
      
       pq.add(new pair(newseclen,secInd));
      }
     return pq.peek().distance;
    }

     public static double optimal(int[] stations, int k) {
        // code here
        int n=stations.length;
        double low=0;
        double high=0;
        for(int i=0;i<n-1;i++){
            high=Math.max(high,(double)stations[i+1]-stations[i]);
        }
        double diff=1e-6;
        while(high-low>diff){
            double mid=low+(high-low)/2;
            int count=noOfgasStations(stations,mid);
            if(count>k){
                low=mid;
            }else{
                high=mid;
            }
        }
        return high;
    }

    public static int noOfgasStations(int stations[],double diff){
        int required=0;
        for(int i=0;i<stations.length-1;i++){
        double count= (stations[i+1]-stations[i])/diff;
        required+=(int)count;
        }
        return required;
    }
    public static void main(String[] args) {
        int stations[]={1,5,6,7,8};
        int k=1; 
        
        System.out.println(bruteforce(stations,k));

        System.out.println(better(stations,k));

        System.out.println(optimal(stations,k));
    }
}
