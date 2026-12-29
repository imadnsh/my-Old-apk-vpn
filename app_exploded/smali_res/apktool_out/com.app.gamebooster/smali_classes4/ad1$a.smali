.class public final Lad1$a;
.super Lad1;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lad1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:Lad1$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lad1$a;

    invoke-direct {v0}, Lad1$a;-><init>()V

    sput-object v0, Lad1$a;->a:Lad1$a;

    return-void
.end method

.method private constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lad1;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method
