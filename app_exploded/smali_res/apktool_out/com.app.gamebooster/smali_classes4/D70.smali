.class public final LD70;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ljava/io/FileOutputStream;

.field public g:Ljava/io/FileOutputStream;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LE70;

.field public j:I


# direct methods
.method public constructor <init>(LE70;LAF;)V
    .locals 0

    iput-object p1, p0, LD70;->i:LE70;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LD70;->h:Ljava/lang/Object;

    iget p1, p0, LD70;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LD70;->j:I

    iget-object p1, p0, LD70;->i:LE70;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LE70;->b(Ljava/lang/Object;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
