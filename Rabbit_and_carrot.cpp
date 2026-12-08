#include<iostream>
#include<queue>
#include<set>
#include<vector>
#include<algorithm>
using namespace std;


void solve()
{
	int R , C;
	cin >> R >> C;
	
	vector<string> g(R);
	
	for(int i = 0;i<R;i++)
		{
			string str = "";
			for(int j = 0;j<C;j++){
			string tmp;cin>>tmp;
			str+=tmp[0];
			}
			
			g[i] = str;
		}
		
	queue<pair<int , int>> q;
	
	
	for(int i = 0;i<R;i++){
		for(int j = 0;j<C;j++){
			if(g[i][j] == 'R'){
				q.push({i,j});
			}
		}
	}
	int cnt = 0;
	int diff[8][2] = {{0,1},{1,0},{-1,0},{0,-1},{-1,1} ,{1,-1},{1,1},{-1,-1}};
	while(!q.empty())
	{
		int size = q.size();
		cnt++;
		while(size--)
		{
			auto[r , c ] = q.front();
			q.pop();
			
			
			for(int i = 0;i<8;i++){
				int ar = r + diff[i][0];
				int ac = c + diff[i][1];
			
				if(ar >= 0 && ac >= 0 && ar < R && ac < C && g[ar][ac] != '1'){
					if(g[ar][ac] == 'C'){
						cout << cnt << endl; return ;}
					if(g[ar][ac] == '0'){
					q.push({ar , ac });}	
					}
			}
			
			
		}
		
	}	cout << "-1" << endl;

	
	
	for(int i = 0;i<R;i++){
		for(int j =0;j<C;j++){
			cout << g[i][j];
		}
		cout << endl;
	}
			

}
int main()
{
	ios::sync_with_stdio(true);
    cin.tie(nullptr);

    int t = 1;
    

    while(t--) solve();
	
}
