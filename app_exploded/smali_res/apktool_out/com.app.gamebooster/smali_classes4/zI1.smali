.class public abstract LzI1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lhw;


# instance fields
.field public final a:Lkotlin/jvm/functions/Function1;

.field public final b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LzI1;->a:Lkotlin/jvm/functions/Function1;

    const-string p2, "must return "

    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LzI1;->b:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a(LoA0;)Ljava/lang/String;
    .locals 0

    invoke-static {p0, p1}, LGz0;->R(Lhw;LoA0;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final b(LoA0;)Z
    .locals 2

    iget-object v0, p1, LYe0;->h:LtI0;

    iget-object v1, p0, LzI1;->a:Lkotlin/jvm/functions/Function1;

    invoke-static {p1}, LIR;->e(LlM;)LhI0;

    move-result-object p1

    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final getDescription()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LzI1;->b:Ljava/lang/String;

    return-object v0
.end method
