.class public final Lh72;
.super LLQ;
.source "SourceFile"

# interfaces
.implements LNC;
.implements LFh0;


# instance fields
.field public c:Lf82;

.field public final d:LOl1;


# direct methods
.method public constructor <init>(Lf82;)V
    .locals 2

    invoke-direct {p0}, LLQ;-><init>()V

    iput-object p1, p0, Lh72;->c:Lf82;

    sget-object p1, LY81;->g:LY81;

    new-instance v0, LOl1;

    const/4 v1, 0x0

    invoke-direct {v0, v1, p1}, LOl1;-><init>(Ljava/lang/Object;LbX1;)V

    iput-object v0, p0, Lh72;->d:LOl1;

    new-instance p1, Lr9;

    const/4 v0, 0x6

    invoke-direct {p1, p0, v0}, Lr9;-><init>(Ljava/lang/Object;I)V

    sget-object v0, LS32;->a:LLp1;

    new-instance v0, LZ32;

    invoke-direct {v0, v1, v1, p1}, LZ32;-><init>(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)V

    invoke-virtual {p0, v0}, LLQ;->r0(LJQ;)V

    return-void
.end method


# virtual methods
.method public final A(Lk91;)V
    .locals 1

    iget-object v0, p0, Lh72;->d:LOl1;

    invoke-virtual {v0, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    return-void
.end method
