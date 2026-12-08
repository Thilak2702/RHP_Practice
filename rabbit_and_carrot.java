import java.util.*;
public class Main
{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
		int R = sc.nextInt();
		int C = sc.nextInt();
		sc.nextLine();
		char g[][] = new char[R][C];
		
		for(int i = 0;i<R;i++){
			String tmp = sc.nextLine();
			tmp = tmp.replaceAll(" ","");
			for(int j = 0;j<C;j++){
				g[i][j] = tmp.charAt(j);	
			}
		}
		
		Queue<int[]> q = new LinkedList<>();
		
		
		for(int i = 0;i<R;i++){
			for(int j = 0;j<C;j++){
				if(g[i][j] == 'R'){
					q.offer(new int[]{i,j});
				}
			}
		}
		int cnt = 0;
		
		int diff[][] =  {{0,1},{1,0},{-1,0},{0,-1},{-1,1} ,{1,-1},{1,1},{-1,-1}};
		while(!q.isEmpty()){
			int s = q.size();
			cnt++;
			while(s-- > 0)
			{
				int arr[] = q.poll();
				
				int r = arr[0] , c = arr[1];
				
				for(int i = 0;i<8;i++){
					int ar = r + diff[i][0];
					int ac = c + diff[i][1];
					
					if(ar >= 0 && ar < R && ac >= 0 && ac < C && g[ar][ac]!=1){
						if(g[ar][ac] == 'C'){
							System.out.println(cnt);return;
						}
						if(g[ar][ac] == '0'){
						q.offer(new int[]{ar,ac});
						g[ar][ac] = 'x';
						}
					}
				}
			}
		}
		
		System.out.println("-1");
	}
}
