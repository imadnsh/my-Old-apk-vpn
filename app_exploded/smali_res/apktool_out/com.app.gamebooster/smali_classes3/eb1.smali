.class public final Leb1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lcb1;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lcb1;

.field public i:I


# direct methods
.method public constructor <init>(Lcb1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcb1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Leb1;->h:Lcb1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Leb1;->g:Ljava/lang/Object;

    iget p1, p0, Leb1;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Leb1;->i:I

    iget-object p1, p0, Leb1;->h:Lcb1;

    invoke-static {p1, p0}, Lcb1;->c(Lcb1;LAF;)V

    sget-object p1, LTG;->a:LTG;

    return-object p1
.end method
