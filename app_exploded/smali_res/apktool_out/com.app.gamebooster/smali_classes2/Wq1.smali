.class public final LWq1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LTJ;


# instance fields
.field public final a:LTJ;


# direct methods
.method public constructor <init>(LTJ;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LWq1;->a:LTJ;

    return-void
.end method


# virtual methods
.method public final a(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;
    .locals 2

    new-instance v0, LVq1;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LVq1;-><init>(Lkotlin/jvm/functions/Function2;LyF;)V

    iget-object p1, p0, LWq1;->a:LTJ;

    invoke-interface {p1, v0, p2}, LTJ;->a(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final getData()Ly90;
    .locals 1

    iget-object v0, p0, LWq1;->a:LTJ;

    invoke-interface {v0}, LTJ;->getData()Ly90;

    move-result-object v0

    return-object v0
.end method
