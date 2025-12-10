/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package Town;

public class StringUtils {
    private char[] str;

    public StringUtils(String str) {
        this.str = str.toCharArray();
    }

    public String toLowerCase() {
        char[] newStr = new char[str.length];

        for(int j=0; j<this.str.length; j++) {
            int chrCode = (int) this.str[j];

            // Capital letters: 65-90
            // Lowercase letters: 97-122
            // Based on https://www.ascii-code.com/
            if(65 <= chrCode && chrCode <= 90) {
                chrCode += 32;
            }

            newStr[j] = (char) chrCode;
        }

        return String.valueOf(newStr);
    }

    public boolean startsWith(String substr) {
        char[] substrCharArr = substr.toCharArray();

        if(substrCharArr.length > this.str.length) return false;

        for(int j=0; j<substrCharArr.length; j++) {
            int strChrCode = (int) this.str[j];
            int substrChrCode = (int) substrCharArr[j];

            if(strChrCode != substrChrCode) return false;
        }

        return true;
    }

    public boolean endsWith(String substr) {
        char[] substrChrArr = substr.toCharArray();

        if(substrChrArr.length > this.str.length) return false;

        int offset = this.str.length - substrChrArr.length;
        for(int j=0; j<substrChrArr.length; j++) {
            int strChrCode = (int) this.str[offset + j];
            int substrChrCode = (int) substrChrArr[j];

            if(strChrCode != substrChrCode) return false;
        }

        return true;
    }

    public boolean contains(String substr) {
        char[] substrChrArr = substr.toCharArray();
        int substrIdx = 0;

        if(substrChrArr.length == 0) return true;
        if(substrChrArr.length > this.str.length) return false;

        int j=0;
        while(j<this.str.length) {
            substrIdx = 0;

            while(j<this.str.length && this.str[j] != substrChrArr[substrIdx]) j++;
            
            if(j == this.str.length) return false;
            
            substrIdx++;

            int k=j+1;
            while(k<this.str.length && substrIdx < substrChrArr.length) {
                if(this.str[k] != substrChrArr[substrIdx]) break;
                k++;
                substrIdx++;
            }

            if(substrIdx==substrChrArr.length) return true;
            j++;
        }

        return false;
    }

    public boolean equalsIgnoreCase(String substr) {
        String strLower = this.toLowerCase();
        String substrLower = new StringUtils(substr).toLowerCase();
        char[] strChrArr = strLower.toCharArray();
        char[] substrChrArr = substrLower.toCharArray();

        if(strChrArr.length != substrChrArr.length) return false;

        for(int j=0; j<strChrArr.length; j++) {
            if(strChrArr[j] != substrChrArr[j]) return false;
        }

        return true;
    }
}
