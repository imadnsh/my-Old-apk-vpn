.class public final LGg0;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ljava/lang/Object;

.field public g:Landroid/content/Context;

.field public h:I

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:LLg0;

.field public k:I


# direct methods
.method public constructor <init>(LLg0;LAF;)V
    .locals 0

    iput-object p1, p0, LGg0;->j:LLg0;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iput-object p1, p0, LGg0;->i:Ljava/lang/Object;

    iget p1, p0, LGg0;->k:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LGg0;->k:I

    const/4 p1, 0x0

    const/4 v0, 0x0

    iget-object v1, p0, LGg0;->j:LLg0;

    invoke-virtual {v1, p1, v0, p0}, LLg0;->a(Landroid/content/Context;ILAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
