#include<iostream>
#include<vector>
#define INF 2e9
using namespace std;

int find(vector<int> &arr , int node , int ql , int qr , int nl , int nr)
{
	if(ql > nr || qr < nl) return INF;
	if(ql<=nl && qr>=nr) return arr[node];
	
	int mid = (nl+nr)/2;
	
	int lmin = find(arr , node*2 , ql , qr , nl , mid);
	int rmin = find(arr , 2*node+1 , ql , qr , mid+1 , nr);
	
	return min(lmin,rmin);
}
int main()
{
	int N,Q;
	cin >> N >> Q;
	
	int newN = 1;
	
	while(newN < N)
	{
		newN = newN*2;
	}
	
	vector<int> arr(newN*2 , INF);// {i , i , i , i, i ,i , i , i, i , i , i , i , i , i , i , i , i}
	
	for(int i = newN ; i<newN+N;i++){
		cin >> arr[i];                //{i , i , i , i, i ,i , i , i, 3 , 2 , 4 , 5 , 1 ,1 , 5 , 3 , i}
	}
	
	for(int i = newN-1; i>= 0;i--)
	{
		arr[i] = min(arr[i*2] , arr[i*2+1]); //{i , i , i , i, i ,i , 1 , 3, 3 , 2 , 4 , 5 , 1 ,1 , 5 , 3 , i}
	}
	
	while(Q--)
	{
		int st , end; cin >> st >> end;
		
		cout << find(arr ,1, st , end , 1 , newN) << endl;
		
	}
}
