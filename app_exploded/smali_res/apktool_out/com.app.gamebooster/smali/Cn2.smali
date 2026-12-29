.class public final LCn2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/animation/Interpolator;


# instance fields
.field public final synthetic a:LDn2;


# direct methods
.method public constructor <init>(LDn2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LCn2;->a:LDn2;

    return-void
.end method


# virtual methods
.method public final getInterpolation(F)F
    .locals 1

    iget-object v0, p0, LCn2;->a:LDn2;

    iget-object v0, v0, LDn2;->w:LqE1;

    invoke-virtual {v0, p1}, LqE1;->getInterpolation(F)F

    move-result p1

    return p1
.end method
