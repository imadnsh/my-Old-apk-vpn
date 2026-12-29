.class public final LcW0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final b:[I

.field public final c:[LVc2;

.field public final d:[I

.field public final e:[[[I

.field public final f:LVc2;


# direct methods
.method public constructor <init>([I[LVc2;[I[[[ILVc2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LcW0;->b:[I

    iput-object p2, p0, LcW0;->c:[LVc2;

    iput-object p4, p0, LcW0;->e:[[[I

    iput-object p3, p0, LcW0;->d:[I

    iput-object p5, p0, LcW0;->f:LVc2;

    array-length p1, p1

    iput p1, p0, LcW0;->a:I

    return-void
.end method
