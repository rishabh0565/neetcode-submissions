class Solution {

    public  String encode(List<String> strs) {
	       StringBuilder sb = new StringBuilder();
	       for(String s : strs){
	           sb.append(s.length());
	           sb.append("#");
	           sb.append(s);         
	       }
	       return sb.toString();
	    }

	    public  List<String> decode(String str) {
	         List<String> list = new ArrayList<>(); 
	         int pos = 0; 
	         while(pos<str.length()){ 
	            String no = ""; 
	            while(str.charAt(pos) !='#'){
	                 no+=str.charAt(pos); 
	                 pos++; 
	            }
	            pos+=1;
	            int num = Integer.valueOf(no); 
	           String res = "";
	            for(int i = 1 ; i<=num ; i++ ){
	                res+=str.charAt(pos++); 
	            }
	            list.add(res);    
	          }
	     return list;
	         }
    }

