.class public final Lkh0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Landroid/content/Context;

.field public g:Lph0;

.field public h:Ljava/lang/String;

.field public i:Lj41;

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:Loh0;

.field public l:I


# direct methods
.method public constructor <init>(Loh0;LAF;)V
    .locals 0

    iput-object p1, p0, Lkh0;->k:Loh0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lkh0;->j:Ljava/lang/Object;

    iget p1, p0, Lkh0;->l:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lkh0;->l:I

    iget-object p1, p0, Lkh0;->k:Loh0;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0, v0, p0}, Loh0;->a(Landroid/content/Context;Lph0;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
