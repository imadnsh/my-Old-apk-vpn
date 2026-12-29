.class public final Le22;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Lf22;

.field public g:LXK1;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:Lf22;

.field public j:I


# direct methods
.method public constructor <init>(Lf22;LAF;)V
    .locals 0

    iput-object p1, p0, Le22;->i:Lf22;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Le22;->h:Ljava/lang/Object;

    iget p1, p0, Le22;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Le22;->j:I

    iget-object p1, p0, Le22;->i:Lf22;

    invoke-virtual {p1, p0}, Lf22;->a(LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
