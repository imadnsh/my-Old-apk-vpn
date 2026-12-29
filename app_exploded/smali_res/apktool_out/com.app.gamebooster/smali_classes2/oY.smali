.class public final LoY;
.super LK8;
.source "SourceFile"


# instance fields
.field public final synthetic w:LHh;


# direct methods
.method public constructor <init>(LHh;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LoY;->w:LHh;

    return-void
.end method


# virtual methods
.method public final P(LeT1;)F
    .locals 0

    iget-object p1, p0, LoY;->w:LHh;

    invoke-virtual {p1}, LHh;->a()F

    move-result p1

    return p1
.end method

.method public final u0(LeT1;F)V
    .locals 0

    iget-object p1, p0, LoY;->w:LHh;

    invoke-virtual {p1, p2}, LHh;->b(F)V

    return-void
.end method
