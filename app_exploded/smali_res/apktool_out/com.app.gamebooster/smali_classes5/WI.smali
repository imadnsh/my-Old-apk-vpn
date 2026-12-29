.class public final LWI;
.super LPW0;
.source "SourceFile"


# instance fields
.field public final q:Landroid/graphics/RectF;


# direct methods
.method public constructor <init>(LDS1;Landroid/graphics/RectF;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LPW0;-><init>(LBS1;)V

    .line 2
    iput-object p2, p0, LWI;->q:Landroid/graphics/RectF;

    return-void
.end method

.method public constructor <init>(LWI;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, LPW0;-><init>(LPW0;)V

    .line 4
    iget-object p1, p1, LWI;->q:Landroid/graphics/RectF;

    iput-object p1, p0, LWI;->q:Landroid/graphics/RectF;

    return-void
.end method


# virtual methods
.method public final newDrawable()Landroid/graphics/drawable/Drawable;
    .locals 1

    new-instance v0, LXI;

    invoke-direct {v0, p0}, LRW0;-><init>(LPW0;)V

    iput-object p0, v0, LXI;->H:LWI;

    invoke-virtual {v0}, LRW0;->invalidateSelf()V

    return-object v0
.end method
