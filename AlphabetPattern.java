public class AlphabetPattern{
    int mid, left, right, row, col, size;
    String name;
    public AlphabetPattern(){
    }
    public void print(String name, int size){
        this.size=size;
        this.name=name;
        name=name.toUpperCase();
        for(int i=0;i<name.length();i++){
            char letters=name.charAt(i);
            switch(letters){
                case 'A':
                    printA(this.size);
                    break;
                case 'B':
                    printB(this.size);
                    break;
                case 'C':
                    printC(this.size);
                    break;
                case 'D':
                    printD(this.size);
                    break;
                case 'E':
                    printE(this.size);
                    break;
                case 'F':
                    printF(this.size);
                    break;
                case 'G':
                    printG(this.size);
                    break;
                case 'H':
                    printH(this.size);
                    break;
                case 'I':
                    printI(this.size);
                    break;
                case 'J':
                    printJ(this.size);
                    break;
                case 'K':
                    printK(this.size);
                    break;
                case 'L':
                    printL(this.size);
                    break;
                case 'M':
                    printM(this.size);
                    break;
                case 'N':
                    printN(this.size);
                    break;
                case 'O':
                    printO(this.size);
                    break;
                case 'P':
                    printP(this.size);
                    break;
                case 'Q':
                    printQ(this.size);
                    break;
                case 'R':
                    printR(this.size);
                    break;
                case 'S':
                    printS(this.size);
                    break;
                case 'T':
                    printT(this.size);
                    break;
                case 'U':
                    printU(this.size);
                    break;
                case 'V':
                    printV(this.size);
                    break;
                case 'W':
                    printW(this.size);
                    break;
                case 'X':
                    printX(this.size);
                    break;
                case 'Y':
                    printY(this.size);
                    break;
                case 'Z':
                    printZ(this.size);
                   break;                                            
            }
        }
    }
    public void printA(int size){
    mid=size/2;
left=mid-1; right=mid+1;
for(int row=0;row<size;row++)	//3
{
	for(int col=0;col<size;col++)  //
{
if (col==left || col==right || (row==0 && col==mid) || row==mid || (row>mid && (col==0 || col==size-1)))
{
System.out.print("# ");
}
else
{
System.out.print("  ");
}
}
if (row<mid)
{
left--;right++;
}
System.out.println(); //()
}
System.out.println("\n");
}
public void printB(int size){
    mid=size/2;
left=mid-1; right=mid+1;
for(int row=0;row<size;row++)	//3
{
	for(int col=0;col<size;col++)  //
{
if (col==0 || ((row==0 || row==mid || row==size-1) && col < size-1) || (col==size-1 && (row != 0 && row != mid && row != size-1)))
{
System.out.print("# ");
}
else
{
System.out.print("  ");
}
}
if (row<mid)
{
left--;right++;
}
System.out.println(); //()
}
System.out.println("\n");
}
public void printC(int size){
 mid=size/2;
left=mid-1; right=mid+1;
for(int row=0;row<size;row++)	//3
{
	for(int col=0;col<size;col++)  //
{
if (col==0 || row==0 || row==size-1)
{
System.out.print("# ");
}
else
{
System.out.print("  ");
}
}
if (row<mid)
{
left--;right++;
}
System.out.println(); //()
}
System.out.println("\n");
}
public void printE(int size){
    mid=size/2;
left=mid-1; right=mid+1;
for(int row=0;row<size;row++)	//3
{
	for(int col=0;col<size;col++)  //
{
if (col==0 || ((row==0 || row==mid || row==size-1) && col <=size))
{
System.out.print("# ");
}
else
{
System.out.print("  ");
}
}
if (row<mid)
{
left--;right++;
}
System.out.println(); //()
}
System.out.println("\n");
}
public void printF(int size){
    mid=size/2;
left=mid-1; right=mid+1;
for(int row=0;row<size;row++)	//3
{
	for(int col=0;col<size;col++)  //
{
if (col==0 || ((row==0 || row==mid) && col <=size))
{
System.out.print("# ");
}
else
{
System.out.print("  ");
}
}
if (row<mid)
{
left--;right++;
}
System.out.println(); //()
}
System.out.println("\n");
}
public void printH(int size){
    mid=size/2;
left=mid-1; right=mid+1;
for(int row=0;row<size;row++)	//3
{
	for(int col=0;col<size;col++)  //
{
if (col==0 || ((row==mid) && col <=size || col==size-1))
{
System.out.print("# ");
}
else
{
System.out.print("  ");
}
}
if (row<mid)
{
left--;right++;
}
System.out.println(); //()
}
System.out.println("\n");
}
public void printI(int size){
    mid=size/2;
left=mid-1; right=mid+1;
for(int row=0;row<size;row++)	//3
{
	for(int col=0;col<size;col++)  //
{
if (row==0 || col==mid || row==size-1)
{
System.out.print("# ");
}
else
{
System.out.print("  ");
}
}
if (row<mid)
{
left--;right++;
}
System.out.println(); //()
}
System.out.println("\n");
}
public void printL(int size){
    mid=size/2;
left=mid-1; right=mid+1;
for(int row=0;row<size;row++)	//3
{
	for(int col=0;col<size;col++)  //
{
if (col==0 || row==size-1)
{
System.out.print("# ");
}
else
{
System.out.print("  ");
}
}
if (row<mid)
{
left--;right++;
}
System.out.println(); //()
}
System.out.println("\n");
}
public void printM(int size){
    mid=size/2;
left=mid-1; right=mid+1;
for(int row=0;row<size;row++)	//3
{
	for(int col=0;col<size;col++)  //
{
if (col==0 || (row+col==size-1 || (row-col==0)) && row<=mid || col==size-1)
{
System.out.print("# ");
}
else
{
System.out.print("  ");
}
}
if (row<mid)
{
left--;right++;
}
System.out.println(); //()
}
System.out.println("\n");
}
public void printN(int size){
    mid=size/2;
left=mid-1; right=mid+1;
for(int row=0;row<size;row++)	//3
{
	for(int col=0;col<size;col++)  //
{
if (col==0 || (row-col==0) || col==size-1)
{
System.out.print("# ");
}
else
{
System.out.print("  ");
}
}
if (row<mid)
{
left--;right++;
}
System.out.println(); //()
}
System.out.println("\n");
}
public void printO(int size){
    mid=size/2;
left=mid-1; right=mid+1;
for(int row=0;row<size;row++)	//3
{
	for(int col=0;col<size;col++)  //
{
if (((row==0 || row==size-1) && (col!=0 && col!=size-1)) || ((col==0) || (col==size-1)) && (row!=0 && row!=size-1))
{
System.out.print("# ");
}
else
{
System.out.print("  ");
}
}
if (row<mid)
{
left--;right++;
}
System.out.println(); //()
}
System.out.println("\n");
}
public void printQ(int size){
    mid=size/2;
left=mid-1; right=mid+1;
for(int row=0;row<size;row++)	//3
{
	for(int col=0;col<size;col++)  //
{
if (((row==0 || row==size-1) && (col!=0 && col!=size-1)) || ((col==0) || (col==size-1)) && (row!=0 && row!=size-1) || (row-col==0) && row>=mid)
{
System.out.print("# ");
}
else
{
System.out.print("  ");
}
}
if (row<mid)
{
left--;right++;
}
System.out.println(); //()
}
System.out.println("\n");
}
public void printR(int size){
    mid=size/2;
left=mid-1; right=mid+1;
for(int row=0;row<size;row++)	//3
{
	for(int col=0;col<size;col++)  //
{
if (col==0 || ((row==0 || row==mid) && col < size-1) || (col==size-1 && (row != 0 && row != mid)))
{
System.out.print("# ");
}
else
{
System.out.print("  ");
}
}
if (row<mid)
{
left--;right++;
}
System.out.println(); //()
}
System.out.println("\n");
}
public void printP(int size){
    mid=size/2;
left=mid-1; right=mid+1;
for(int row=0;row<size;row++)	//3
{
	for(int col=0;col<size;col++)  //
{
if (col==0 || ((row==0 || row==mid) && col < size-1) || (col==size-1 && (row != 0 && row != mid && row<mid)))
{
System.out.print("# ");
}
else
{
System.out.print("  ");
}
}
if (row<mid)
{
left--;right++;
}
System.out.println(); //()
}
System.out.println("\n");
}
public void printT(int size){
    mid=size/2;
left=mid-1; right=mid+1;
for(int row=0;row<size;row++)	//3
{
	for(int col=0;col<size;col++)  //
{
if (row==0 || col==mid)
{
System.out.print("# ");
}
else
{
System.out.print("  ");
}
}
if (row<mid)
{
left--;right++;
}
System.out.println(); //()
}
System.out.println("\n");
}
public void printS(int size){
    mid=size/2;
left=mid-1; right=mid+1;
for(int row=0;row<size;row++)	//3
{
	for(int col=0;col<size;col++)  //
{
if (row==0 || col==0 && row<=mid || row==mid || col==size-1 && row>mid || row==size-1)
{
System.out.print("# ");
}
else
{
System.out.print("  ");
}
}
if (row<mid)
{
left--;right++;
}
System.out.println(); //()
}
System.out.println("\n");
}
public void printU(int size){
    mid=size/2;
left=mid-1; right=mid+1;
for(int row=0;row<size;row++)	//3
{
	for(int col=0;col<size;col++)  //
{
if (((col==0 || col==size-1) && row != size-1)|| (row==size-1 && col !=0 && col !=size-1) )
{
System.out.print("# ");
}
else
{
System.out.print("  ");
}
}
if (row<mid)
{
left--;right++;
}
System.out.println(); //()
}
System.out.println("\n");
}
public void printV(int size){
    mid=size/2;
left=mid-1; right=mid+1;
for(int row=0;row<=mid;row++)	//3
{
	for(int col=0;col<size;col++)  //
{
if ((col==row || row+col==size-1))
{
System.out.print("# ");
}
else
{
System.out.print("  ");
}
}
if (row<mid)
{
left--;right++;
}
System.out.println(); //()
}
System.out.println("\n");
}
public void printW(int size){
    mid=size/2;
left=mid-1; right=mid+1;
for(int row=0;row<size;row++)	//3
{
	for(int col=0;col<size;col++)  //
{
if (col==0 || (row+col==size-1 && row>=mid)|| (row-col==0) && row>=mid || col==size-1)
{
System.out.print("# ");
}
else
{
System.out.print("  ");
}
}
if (row<mid)
{
left--;right++;
}
System.out.println(); //()
}
System.out.println("\n");
}
public void printK(int size){
    mid=size/2;
left=mid-1; right=mid+1;
for(int row=0;row<size;row++)	//3
{
	for(int col=0;col<size;col++)  //
{
if (col == 0 || (row + col == mid && row <= mid) || (row - col == mid && row >= mid))
{
System.out.print("# ");
}
else
{
System.out.print("  ");
}
}
if (row<mid)
{
left--;right++;
}
System.out.println(); //()
}
System.out.println("\n");
}
public void printX(int size){
    mid=size/2;
left=mid-1; right=mid+1;
for(int row=0;row<size;row++)	//3
{
	for(int col=0;col<size;col++)  //
{
if (row==col || row+col==size-1)
{
System.out.print("# ");
}
else
{
System.out.print("  ");
}
}
if (row<mid)
{
left--;right++;
}
System.out.println(); //()
}
System.out.println("\n");
}
public void printY(int size){
    mid=size/2;
left=mid-1; right=mid+1;
for(int row=0;row<size;row++)	//3
{
	for(int col=0;col<size;col++)  //
{
if (row==col && row<mid || row+col==size-1)
{
System.out.print("# ");
}
else
{
System.out.print("  ");
}
}
if (row<mid)
{
left--;right++;
}
System.out.println(); //()
}
System.out.println("\n");
}
public void printZ(int size){
    mid=size/2;
left=mid-1; right=mid+1;
for(int row=0;row<size;row++)	//3
{
	for(int col=0;col<size;col++)  //
{
if (row==0 || row==size-1 || row+col==size-1)
{
System.out.print("# ");
}
else
{
System.out.print("  ");
}
}
if (row<mid)
{
left--;right++;
}
System.out.println(); //()
}
System.out.println("\n");
}
public void printJ(int size){
    mid=size/2;
left=mid-1; right=mid+1;
for(int row=0;row<size;row++)	//3
{
	for(int col=0;col<size;col++)  //
{
if (row==0 || col==mid || (row==size-1 && col<mid))
{
System.out.print("# ");
}
else
{
System.out.print("  ");
}
}
if (row<mid)
{
left--;right++;
}
System.out.println(); //()
}
System.out.println("\n");
}
public void printG(int size){
    mid=size/2;
left=mid-1; right=mid+1;
for(int row=0;row<size;row++)	//3
{
	for(int col=0;col<size;col++)  //
{
if ((row==0 && col!=0 && col!=size-1) || (col==0 && row!=0 && row!=size-1) || (row==size-1 && col!=0 && col!=size-1) || (row==mid && col>=mid) || (col==size-1 && row>mid && row!=size-1))
{
System.out.print("# ");
}
else
{
System.out.print("  ");
}
}
if (row<mid)
{
left--;right++;
}
System.out.println(); //()
}
System.out.println("\n");
}
public void printD(int size){
    mid=size/2;
left=mid-1; right=mid+1;
for(int row=0;row<size;row++)	//3
{
	for(int col=0;col<size;col++)  //
{
if (col==0 || (row==0 && col!=size-1)|| (row==size-1 && col!=size-1) || (col==size-1 && row!=0 && row!=size-1)) 
{
System.out.print("# ");
}
else
{
System.out.print("  ");
}
}
if (row<mid)
{
left--;right++;
}
System.out.println(); //()
}
System.out.println("\n");
}
}