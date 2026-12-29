.class public final Lre1$a;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lre1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# static fields
.field public static final i:Lre1$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lre1$a;

    invoke-direct {v0}, Lre1$a;-><init>()V

    sput-object v0, Lre1$a;->i:Lre1$a;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    new-instance v0, LJe1;

    invoke-direct {v0}, LJe1;-><init>()V

    return-object v0
.end method
