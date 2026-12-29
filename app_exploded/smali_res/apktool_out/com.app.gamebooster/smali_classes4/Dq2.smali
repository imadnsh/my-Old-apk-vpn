.class public final LDq2;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:I

.field public g:I

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LNq2;

.field public j:I


# direct methods
.method public constructor <init>(LNq2;LAF;)V
    .locals 0

    iput-object p1, p0, LDq2;->i:LNq2;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LDq2;->h:Ljava/lang/Object;

    iget p1, p0, LDq2;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LDq2;->j:I

    iget-object p1, p0, LDq2;->i:LNq2;

    invoke-static {p1, p0}, LNq2;->a(LNq2;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
