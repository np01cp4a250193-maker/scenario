public class BookCorner{
    public static void main (String[]args){
        String[] categories= {"Fiction","Nepali"};
        String[][] titles = new String[5][2];
        double [][] price = new double [5][2];
        titles[0][0]="Asathamati-5";
        price[0][0] = 700.00;
        titles [1][0] = "Muna Madan";
        price [1][0] = 900.00;
        for (int i=0;i<categories.length;i++){
             System.out.println("Categories :" + categories[i]);
             for (int j = 0; j< titles[i].length;j++){
                 if (titles [i][j] !=null){
                     System.out.println("Title :"+ titles[i][j]+" | Price :"+price[i][j]);
                 }
             }
         }
    }
}