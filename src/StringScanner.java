class StringScanner {
    private String input;
    private Integer index;
 
    StringScanner(String var1) {
       this.input = var1;
       this.index = -1;
    }
 
    public char charAt() {
       return this.input.charAt(this.index);
    }
 
    public char showNextChar() {
       return this.input.charAt(this.index + 1);
    }
 
    public char showNextChar2() {
       return this.input.charAt(this.index + 2);
    }
 
    public char nextChar() {
       return this.input.charAt(this.index = this.index + 1);
    }
 
    public void moveBack() {
      
       this.index = this.index - 1;
    }
 
    public void moveForward() {
       
       this.index = this.index + 1;
    }
 
    public void resetIndex() {
       this.index = -1;
    }
 
    public Boolean hasNext() {
       return this.index < this.input.length() - 1;
    }
 }
 