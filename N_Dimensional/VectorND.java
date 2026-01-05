package N_Dimensional;
import java.util.*;
public class VectorND implements  Cloneable, Iterable<Double> {
    private List<Double> coordinates;

    public VectorND (List<Double> values){
        this.coordinates = new ArrayList<>(values);
    }

    public double get(int i){
        return coordinates.get(i);
    }

    public void set(int i, double val){
        coordinates.set(i,val);
    }

    //length: return no of dimensions
    public int length(){
        return coordinates.size();
    }

    //add(other): return new vector (sum of this + other)
    public VectorND add(VectorND other) {
        if (this.length() != other.length()) {
            throw new IllegalArgumentException(" vector must have the same dimensions");
        }
        List<Double> result = new ArrayList<>();
        for( int i = 0; i < length();i ++){
            result.add(this.get(i) + other.get(i));
        }
        return new VectorND(result);
    }
    //clone: deep copy
    public VectorND clone(){
        return new VectorND(new ArrayList<>(this.coordinates));
    }

    public String toString(){
        return "<" + String.join(" . ", coordinates.stream().map(String :: valueOf).toList() + " > ");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj ) return true;
        if(!(obj instanceof VectorND)) return false;
        VectorND other  = (VectorND) obj;
        return this.coordinates.equals(other.coordinates);
    }
    public Iterator<Double> iterator() {
        return coordinates.iterator();
    }
        public List<Double> getCoordinates() {
            return new ArrayList<>(coordinates);
        }
    }


