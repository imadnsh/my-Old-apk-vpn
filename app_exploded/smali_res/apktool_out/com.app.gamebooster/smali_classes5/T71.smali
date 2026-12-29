.class public final LT71;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ljava/lang/String;

.field public g:Z

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LO5;

.field public j:I


# direct methods
.method public constructor <init>(LO5;LAF;)V
    .locals 0

    iput-object p1, p0, LT71;->i:LO5;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iput-object p1, p0, LT71;->h:Ljava/lang/Object;

    iget p1, p0, LT71;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LT71;->j:I

    const/4 p1, 0x0

    const/4 v0, 0x0

    iget-object v1, p0, LT71;->i:LO5;

    invoke-virtual {v1, p1, v0, p0}, LO5;->s(Ljava/lang/String;ZLAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
