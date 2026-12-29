.class public final LGo1;
.super LAF;
.source "SourceFile"


# instance fields
.field public f:Ljava/lang/CharSequence;

.field public g:Ljava/lang/Object;

.field public h:Lj41;

.field public i:J

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:LNo1;

.field public l:I


# direct methods
.method public constructor <init>(LNo1;LAF;)V
    .locals 0

    iput-object p1, p0, LGo1;->k:LNo1;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iput-object p1, p0, LGo1;->j:Ljava/lang/Object;

    iget p1, p0, LGo1;->l:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LGo1;->l:I

    const-wide/16 v2, 0x0

    const/4 v4, 0x0

    iget-object v0, p0, LGo1;->k:LNo1;

    const/4 v1, 0x0

    move-object v5, p0

    invoke-static/range {v0 .. v5}, LNo1;->a(LNo1;Ljava/lang/CharSequence;JLandroid/view/textclassifier/TextClassifier;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
