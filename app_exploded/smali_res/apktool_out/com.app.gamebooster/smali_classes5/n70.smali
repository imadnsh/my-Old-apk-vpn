.class public final Ln70;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ljava/lang/Object;

.field public g:Ljava/io/FileInputStream;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:Lo70;

.field public j:I


# direct methods
.method public constructor <init>(Lo70;LAF;)V
    .locals 0

    iput-object p1, p0, Ln70;->i:Lo70;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Ln70;->h:Ljava/lang/Object;

    iget p1, p0, Ln70;->j:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Ln70;->j:I

    iget-object p1, p0, Ln70;->i:Lo70;

    invoke-static {p1, p0}, Lo70;->a(Lo70;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
