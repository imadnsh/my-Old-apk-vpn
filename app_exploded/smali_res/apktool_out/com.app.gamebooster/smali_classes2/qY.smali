.class public final LqY;
.super LHh;
.source "SourceFile"


# instance fields
.field public final synthetic c:LfG;

.field public final synthetic d:Lk0;


# direct methods
.method public constructor <init>(LfG;Lk0;)V
    .locals 0

    iput-object p1, p0, LqY;->c:LfG;

    iput-object p2, p0, LqY;->d:Lk0;

    const/4 p1, 0x4

    invoke-direct {p0, p1}, LHh;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()F
    .locals 1

    iget-object v0, p0, LqY;->c:LfG;

    invoke-virtual {v0}, LfG;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    return v0
.end method

.method public final b(F)V
    .locals 1

    iget-object v0, p0, LqY;->d:Lk0;

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    invoke-virtual {v0, p1}, Lk0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
