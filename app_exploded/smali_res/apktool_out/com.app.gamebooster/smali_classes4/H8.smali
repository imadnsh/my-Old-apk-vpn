.class public final LH8;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LH8;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LH8;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LH8;->a:LH8;

    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;)V
    .locals 0

    invoke-static {p1}, Li8;->w(Landroid/view/View;)V

    return-void
.end method

.method public final b(Landroid/view/View;)V
    .locals 1

    sget-object v0, LG8;->a:LG8;

    sget-object v0, LG8;->a:LG8;

    sget-object v0, LG8;->a:LG8;

    invoke-static {p1, v0}, Li8;->y(Landroid/view/View;Landroid/view/translation/ViewTranslationCallback;)V

    return-void
.end method
