import java.util.*;

class sofa
{
    int fsr , fsc , ssr , ssc;
    char dir;
    int moves;

    sofa(int fsr , int fsc , int ssr , int ssc , char dir , int cnt)
    {
        this.fsr = fsr;
        this.fsc = fsc;
        this.ssr = ssr;
        this.ssc = ssc;
        this.dir = dir;
        this.moves = cnt;
    }
public class Main
{
    public static Boolean canAdd(int fsr , int fsc , int ssr , int ssc , Set<String> vis)
    {
        String str = fsr + "-" + fsc + "-" + ssr + "-" + ssc;
        if(vis.contains(str)){
            return false;
        }
        else
        {vis.add(str);
            return true;
        }
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();

        char g[][] = new char[N][M];
        Queue<sofa> q = new LinkedList<>();
        Set<String> vis = new HashSet<>();
        int fsr , fsc , ssr , ssc , sofaCnt = 0;
        fsc = fsr = ssr = ssc = -1;
        for(int i = 0;i<N;i++){
            for(int j = 0;j<M;j++){
                g[i][j] = sc.next().charAt(0);     
                       }
        }
    
        for(int i = 0;i<N;i++){
            for(int j = 0;j<M;j++){
                if(g[i][j] == 's'){
                    sofaCnt++;
                    if(sofaCnt == 1){
                        fsr = i;fsc = j;
                    }
                    else{
                        ssr = i;ssc = j;
                        canAdd(fsr , fsc , ssr , ssc , vis);
                        q.add(new sofa(fsr , fsc , ssr , ssc , (fsr == ssr ? 'H' : 'V') , 0 ));
                    }
                }}}

        while(!q.isEmpty())
        {
            sofa s = q.poll();
            if(g[s.fsr][s.fsc] == 'S' && g[s.ssr][s.ssc] == 'S'){
                System.out.println(s.moves);return;
            }
            if(s.dir == 'H'){
    
                if(s.ssc<M-1 && g[s.ssr][s.ssc+1] != 'H'){
                    if(canAdd(s.fsr , s.fsc+1 , s.ssr , s.ssc+1 , vis))
                    {
                        q.add(new sofa(s.fsr , s.fsc+1 , s.ssr , s.ssc+1 , 'H' , s.moves+1));
                    }}
          
                if(s.fsc > 0 && g[s.fsr][s.fsc-1] != 'H'){
                    if(canAdd(s.fsr , s.fsc-1 , s.ssr , s.ssc-1 , vis))
                    {
                     q.add(new sofa(s.fsr , s.fsc-1 , s.ssr , s.ssc-1 , 'H' , s.moves+1));
                    }
                }
          
                if(s.fsr > 0 && g[s.fsr-1][s.fsc] != 'H' && g[s.ssr-1][s.ssc] != 'H'){
                    if(canAdd(s.fsr-1 , s.fsc , s.ssr-1 , s.ssc , vis))
                    {
                        q.add(new sofa(s.fsr-1 , s.fsc , s.ssr-1 , s.ssc , 'H' , s.moves+1));
                    }
                }
           
                if(s.fsr < N-1 && g[s.fsr+1][s.fsc] != 'H' && g[s.ssr+1][s.ssc] != 'H'){
                    if(canAdd(s.fsr+1 , s.fsc , s.ssr+1 , s.ssc , vis))
                    {
                        q.add(new sofa(s.fsr+1 , s.fsc , s.ssr+1 , s.ssc , 'H' , s.moves+1));
                    }
                }
         
                if(s.fsr < N-1 && g[s.fsr+1][s.fsc] != 'H' && g[s.ssr+1][s.ssc] != 'H'){
                    if(canAdd(s.fsr , s.fsc , s.fsr+1 , s.fsc , vis))                          {
                        q.add(new sofa(s.fsr , s.fsc , s.fsr+1 , s.fsc , 'V' , s.moves+1));
                    }
                    if(canAdd(s.ssr , s.ssc , s.ssr+1 , s.ssc , vis))      
                    {
                       
                        q.add(new sofa(s.ssr , s.ssc , s.ssr+1 , s.ssc , 'V' , s.moves+1));
                    }
                }
            
                if(s.fsr > 0 && g[s.fsr-1][s.fsc] != 'H' && g[s.ssr-1][s.ssc] != 'H'){
                    if(canAdd(s.fsr-1 , s.fsc , s.fsr , s.fsc , vis))
                    {
                        q.add(new sofa(s.fsr-1 , s.fsc , s.fsr , s.fsc , 'V' , s.moves+1));
                    }
                    if(canAdd(s.ssr-1 , s.ssc , s.ssr , s.ssc , vis))
                    {
                        q.add(new sofa(s.ssr-1 , s.ssc , s.ssr , s.ssc , 'V' , s.moves+1));
                    }
                }
            }

            else if(s.dir == 'V')
            {
         
                if(s.fsr > 0 && g[s.fsr-1][s.fsc] != 'H'){
                    if(canAdd(s.fsr-1 , s.fsc , s.ssr-1 , s.ssc , vis))
                    {
                        q.add(new sofa(s.fsr-1 , s.fsc , s.ssr-1 , s.ssc , 'V' , s.moves+1));
                    }
                }
           
                if(s.ssr < N-1 && g[s.ssr+1][s.ssc] != 'H'){
                    if(canAdd(s.fsr+1 , s.fsc , s.ssr+1 , s.ssc , vis))
                    {
                        q.add(new sofa(s.fsr+1 , s.fsc , s.ssr+1 , s.ssc , 'V' , s.moves+1));
                    }
                }
            
                if(s.ssc < M-1 && g[s.fsr][s.fsc+1] != 'H' && g[s.ssr][s.ssc+1] != 'H'){
                    if(canAdd(s.fsr , s.fsc+1 , s.ssr , s.ssc+1 , vis))
                    {
                        q.add(new sofa(s.fsr , s.fsc+1 , s.ssr , s.ssc+1 , 'V' , s.moves+1));
                    }
                }
           
                if(s.fsc > 0 && g[s.fsr][s.fsc-1] != 'H' && g[s.ssr][s.ssc-1] != 'H'){
                    if(canAdd(s.fsr , s.fsc-1 , s.ssr , s.ssc-1 , vis))
                    {
                        q.add(new sofa(s.fsr , s.fsc-1 , s.ssr , s.ssc-1 , 'V' , s.moves+1));
                    }
                }
       
                if(s.fsc < M-1 && g[s.fsr][s.fsc+1] != 'H' && g[s.ssr][s.ssc+1] != 'H'){
                    if(canAdd(s.fsr , s.fsc , s.fsr , s.fsc+1 , vis))       
                    {
                        q.add(new sofa(s.fsr , s.fsc , s.fsr , s.fsc+1 , 'H' , s.moves+1));
                    }
                    
                    
                    if(canAdd(s.ssr , s.ssc , s.ssr , s.ssc+1 , vis))      
                    {
                        q.add(new sofa(s.ssr , s.ssc , s.ssr , s.ssc+1 , 'H' , s.moves+1));
                    }
           
                if(s.fsc > 0 && g[s.fsr][s.fsc-1] != 'H' && g[s.ssr][s.ssc-1] != 'H'){
                    if(canAdd(s.fsr , s.fsc-1 , s.fsr , s.fsc , vis))
                    {
                        q.add(new sofa(s.fsr , s.fsc-1 , s.fsr , s.fsc , 'H' , s.moves+1));
                    }
                    if(canAdd(s.ssr , s.ssc-1 , s.ssr , s.ssc , vis))
                    {
                        q.add(new sofa(s.ssr , s.ssc-1 , s.ssr , s.ssc , 'H' , s.moves+1));
                    }
             }
            }
        }

        System.out.println("Impossible");
    }
}
