.class public final LHk1;
.super LFB1;
.source "SourceFile"


# instance fields
.field public final f:Lkotlin/jvm/functions/Function1;

.field public final g:LH9;


# direct methods
.method public constructor <init>(LIe0;Lkotlin/jvm/functions/Function1;I)V
    .locals 2

    const/16 v0, 0x12

    invoke-direct {p0, v0}, LFB1;-><init>(I)V

    iput-object p2, p0, LHk1;->f:Lkotlin/jvm/functions/Function1;

    new-instance v0, LH9;

    invoke-direct {v0}, LH9;-><init>()V

    new-instance v1, LBk1;

    invoke-direct {v1, p2, p1}, LBk1;-><init>(Lkotlin/jvm/functions/Function1;LIe0;)V

    invoke-virtual {v0, p3, v1}, LH9;->a(ILxL0;)V

    iput-object v0, p0, LHk1;->g:LH9;

    return-void
.end method


# virtual methods
.method public final g0()LH9;
    .locals 1

    iget-object v0, p0, LHk1;->g:LH9;

    return-object v0
.end method
