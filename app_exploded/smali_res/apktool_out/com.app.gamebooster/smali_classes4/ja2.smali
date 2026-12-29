.class public final synthetic Lja2;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 7

    const-string v6, "launchOnDefault(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/Job;"

    const/4 v2, 0x0

    const/4 v1, 0x1

    const-class v3, LAe1;

    const-string v5, "launchOnDefault"

    move-object v0, p0

    move-object v4, p1

    invoke-direct/range {v0 .. v6}, Laf0;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lkotlin/jvm/functions/Function1;

    const-string v0, "p0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lot;->receiver:Ljava/lang/Object;

    check-cast v0, LAe1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, LAe1;->a(Lkotlin/jvm/functions/Function1;)LzZ1;

    move-result-object p1

    return-object p1
.end method
