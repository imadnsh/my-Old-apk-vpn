.class public final LJz;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LJz;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LJz;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LJz;->a:LJz;

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;I)I
    .locals 0

    invoke-virtual {p1, p2}, Landroid/content/Context;->getColor(I)I

    move-result p1

    return p1
.end method
