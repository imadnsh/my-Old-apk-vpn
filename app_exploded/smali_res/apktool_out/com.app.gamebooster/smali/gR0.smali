.class public final LgR0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    iput-boolean p1, p0, LgR0;->i:Z

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, LZQ0;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, LgR0;->i:Z

    if-eqz v0, :cond_0

    new-instance v0, LUQ0;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LUQ0;-><init>(LZQ0;LyF;)V

    const/4 p1, 0x1

    invoke-static {v0, p1}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
