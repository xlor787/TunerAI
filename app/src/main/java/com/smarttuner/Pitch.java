package com.smarttuner;
public class Pitch {
 public static double detect(short[] s,int rate){int max=rate/40,min=rate/2000,window=s.length-max; if(window<=0)return 0;double energy=0,mean=0;for(short v:s)mean+=v;mean/=s.length;for(short v:s)energy+=(v-mean)*(v-mean);if(Math.sqrt(energy/s.length)<65)return 0;double[] d=new double[max+1];double sum=0;d[0]=1;for(int t=1;t<=max;t++){double v=0;for(int i=0;i<window;i++){double delta=s[i]-s[i+t];v+=delta*delta;}sum+=v;d[t]=sum==0?1:v*t/sum;}int best=-1;for(int t=min;t<max;t++){if(d[t]<0.16){while(t<max&&d[t+1]<d[t])t++;best=t;break;}}if(best<0)return 0;double lag=best;if(best>0&&best<max){double a=d[best-1],b=d[best],c=d[best+1],den=a-2*b+c;if(Math.abs(den)>1e-12)lag+=0.5*(a-c)/den;}return rate/lag;}
}
