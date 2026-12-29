.class public final Lng;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LcI0;


# static fields
.field public static final a:Lng;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lng;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lng;->a:Lng;

    return-void
.end method

.method public static final b()LQp0;
    .locals 4

    sget-object v0, Lng;->a:Lng;

    invoke-virtual {v0}, Lng;->a()LjU;

    move-result-object v0

    iget-object v0, v0, LjU;->b:Ljava/lang/Object;

    check-cast v0, LTs;

    iget-object v0, v0, LTs;->e:Ljava/lang/Object;

    check-cast v0, LsM1;

    const-class v1, LQp0;

    sget-object v2, LIF1;->a:LJF1;

    const/4 v3, 0x0

    invoke-static {v2, v1, v0, v3, v3}, LLz;->f(LJF1;Ljava/lang/Class;LsM1;LLv1;Lwl1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LQp0;

    return-object v0
.end method


# virtual methods
.method public final a()LjU;
    .locals 2

    sget-object v0, LwN;->g:LjU;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "KoinApplication has not been started"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
