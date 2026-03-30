package pilha;

public class PilhaInt {
    private static class No { int v; No nx; No(int v, No nx){ this.v=v; this.nx=nx; } }
    private No topo; private int tam;
    public void push(int v){ topo = new No(v, topo); tam++; }
    public int pop(){ if(isEmpty()) throw new IllegalStateException("Pilha vazia"); int v=topo.v; topo=topo.nx; tam--; return v; }
    public int top(){ if(isEmpty()) throw new IllegalStateException("Pilha vazia"); return topo.v; }
    public boolean isEmpty(){ return tam==0; }
    public int size(){ return tam; }
    public void clear(){ topo=null; tam=0; }
    @Override public String toString(){ StringBuilder sb=new StringBuilder("[topo -> "); for(No n=topo;n!=null;n=n.nx){ sb.append(n.v); if(n.nx!=null) sb.append(", "); } return sb.append("]").toString(); }
}