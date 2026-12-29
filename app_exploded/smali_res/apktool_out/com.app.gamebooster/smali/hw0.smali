.class public abstract Lhw0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LKV0;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    sget-object v0, LAu2;->c:Lou2;

    sget-object v1, LAu2;->e:Luu2;

    invoke-static {}, Ljw0;->e()Ljw0;

    move-result-object v2

    new-instance v3, LKV0;

    invoke-direct {v3, v0, v1, v2}, LKV0;-><init>(LAu2;LAu2;Ljava/lang/Object;)V

    sput-object v3, Lhw0;->a:LKV0;

    return-void
.end method
