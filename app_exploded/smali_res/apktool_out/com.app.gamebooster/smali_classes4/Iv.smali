.class public final LIv;
.super LDv;
.source "SourceFile"


# instance fields
.field public final e:LP32;


# direct methods
.method public constructor <init>(LHe0;Ly90;LHG;ILcr;)V
    .locals 0

    invoke-direct {p0, p4, p5, p3, p2}, LDv;-><init>(ILcr;LHG;Ly90;)V

    check-cast p1, LP32;

    iput-object p1, p0, LIv;->e:LP32;

    return-void
.end method


# virtual methods
.method public final f(LHG;ILcr;)Lwv;
    .locals 6

    new-instance v0, LIv;

    iget-object v1, p0, LIv;->e:LP32;

    iget-object v2, p0, LDv;->d:Ly90;

    move-object v3, p1

    move v4, p2

    move-object v5, p3

    invoke-direct/range {v0 .. v5}, LIv;-><init>(LHe0;Ly90;LHG;ILcr;)V

    return-object v0
.end method

.method public final i(LA90;LyF;)Ljava/lang/Object;
    .locals 2

    new-instance v0, LHv;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, LHv;-><init>(LIv;LA90;LyF;)V

    invoke-static {v0, p2}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
