.class public final LrS1;
.super Landroid/text/style/CharacterStyle;
.source "SourceFile"

# interfaces
.implements Landroid/text/style/UpdateAppearance;


# instance fields
.field public final a:LqS1;

.field public final b:F

.field public final c:LOl1;

.field public final d:LrR;


# direct methods
.method public constructor <init>(LqS1;F)V
    .locals 2

    invoke-direct {p0}, Landroid/text/style/CharacterStyle;-><init>()V

    iput-object p1, p0, LrS1;->a:LqS1;

    iput p2, p0, LrS1;->b:F

    new-instance p1, LoV1;

    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    invoke-direct {p1, v0, v1}, LoV1;-><init>(J)V

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, LrS1;->c:LOl1;

    new-instance p1, LKN1;

    const/4 p2, 0x3

    invoke-direct {p1, p0, p2}, LKN1;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1}, Lje0;->t(Lte0;)LrR;

    move-result-object p1

    iput-object p1, p0, LrS1;->d:LrR;

    return-void
.end method


# virtual methods
.method public final updateDrawState(Landroid/text/TextPaint;)V
    .locals 1

    iget v0, p0, LrS1;->b:F

    invoke-static {p1, v0}, LUv2;->k0(Landroid/text/TextPaint;F)V

    iget-object v0, p0, LrS1;->d:LrR;

    invoke-virtual {v0}, LrR;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/Shader;

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    return-void
.end method
