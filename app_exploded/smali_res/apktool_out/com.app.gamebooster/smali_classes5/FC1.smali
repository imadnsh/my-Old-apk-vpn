.class public final LFC1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/text/Spannable;

.field public final b:I

.field public final c:Z

.field public final d:F

.field public final e:F

.field public final f:F

.field public final g:F

.field public final h:I

.field public final i:I

.field public final j:I


# direct methods
.method public constructor <init>(Landroid/text/Spannable;IIII)V
    .locals 11

    const/high16 v6, -0x40800000    # -1.0f

    const/high16 v7, -0x40800000    # -1.0f

    const/4 v3, 0x0

    const/high16 v4, -0x40800000    # -1.0f

    const/high16 v5, -0x40800000    # -1.0f

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move v8, p3

    move v9, p4

    move/from16 v10, p5

    .line 12
    invoke-direct/range {v0 .. v10}, LFC1;-><init>(Landroid/text/Spannable;IZFFFFIII)V

    return-void
.end method

.method public constructor <init>(Landroid/text/Spannable;IZFFFFIII)V
    .locals 1

    const-string v0, "text"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LFC1;->a:Landroid/text/Spannable;

    .line 3
    iput p2, p0, LFC1;->b:I

    .line 4
    iput-boolean p3, p0, LFC1;->c:Z

    .line 5
    iput p4, p0, LFC1;->d:F

    .line 6
    iput p5, p0, LFC1;->e:F

    .line 7
    iput p6, p0, LFC1;->f:F

    .line 8
    iput p7, p0, LFC1;->g:F

    .line 9
    iput p8, p0, LFC1;->h:I

    .line 10
    iput p9, p0, LFC1;->i:I

    .line 11
    iput p10, p0, LFC1;->j:I

    return-void
.end method
