package com.spring.SpringBatch.test;

public final class ImmutableClassRevised {
    private final String var1;
    private final String var2;
    private final Integer var3;

    public String getVar1() {
        return var1;
    }

    public String getVar2() {
        return var2;
    }

    public Integer getVar3() {
        return var3;
    }

    public ImmutableClassRevised(String var1, String var2, Integer var3){
        this.var1 = var1;
        this.var2 = var2;
        this.var3 = var3;
    }

    @Override
    public String toString() {
        return "ImmutableClassRevised{" +
                "var1='" + var1 + '\'' +
                ", var2='" + var2 + '\'' +
                ", var3=" + var3 +
                '}';
    }
}
